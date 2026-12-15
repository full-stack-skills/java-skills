# 四种消息系统的发送与确认

先查目标版本、部署拓扑、复制与持久化、目标订阅、消费模式、重试配置和监听器事务。客户端返回成功的含义随配置变化。下列行为要在目标项目的有效配置下核实。

## Kafka · 可回放事件流

- **发送**　以稳定实体键分区，确保同键有序发布，扩分区和分区器变更可能重映射。检查发送 Future 或回调中的异常、topic、partition 与 offset。可靠写入评估 `acks=all`、副本数、`min.insync.replicas` 与故障选主策略。`all` 指当前 ISR，副本不足时应按配置拒写，不能等同所有物理副本。
- **重试**　核对 `enable.idempotence` 与 acks、retries、在途请求数的兼容条件。生产者协议去重覆盖其支持的重试范围，应用主动重发、重启后的重复事件与外部写入仍须业务幂等。Kafka 事务可覆盖 Kafka 内的读、处理、写和位点提交，配合合适的消费隔离，不能自动覆盖独立数据库或 HTTP。
- **消费**　明确谁提交位点。手动接管时关闭自动提交，Spring Kafka 核实容器 AckMode、事务、错误处理器、恢复器以及监听线程约束。每个分区只推进已连续完成记录对应的下一读取位置，不能用本次 poll 结束位置代替。实际 offset 可能稀疏，按交付顺序追踪完成前缀。
- **例子**　同一分区 100、101、102 依次交付，100 和 102 已入库，101 失败。可提交 101，禁止提交 103。提交位点或暂停分区不会让当前读取位置回退。由容器错误处理器保留失败记录重试，或由消费线程在仍持有分区时 seek 到 101，重放 102 需幂等。其他分区可按各自进度推进。若要求副作用严格有序，101 未解决前就不应执行 102。
- **恢复**　控制 poll 批量、处理耗时和 `max.poll.interval.ms`，重平衡时停止已撤销分区的工作与越权提交。非阻塞重试主题可能改变原顺序，按实体顺序要求决定是否阻塞。DLT 发送失败不可悄悄推进原位点。

核对 [生产者配置](https://kafka.apache.org/41/configuration/producer-configs/)、[消费者位置与提交](https://kafka.apache.org/41/javadoc/org/apache/kafka/clients/consumer/KafkaConsumer.html) 和 [Spring Kafka 容器](https://docs.spring.io/spring-kafka/reference/kafka/receiving-messages/message-listener-container.html)。Kafka 链接为 4.1 示例，其他版本查对应文档。

## RabbitMQ · 路由与任务队列

- **发送**　核对 exchange、binding、routing key、目标队列类型与持久性、消息持久标志和复制策略。使用 publisher confirms 跟踪 Broker 确认，启用 `mandatory` 与 return 处理不可路由消息，按本次发布标识关联结果。遇到 return 即使 confirm ACK 也不能判为目标送达。存在备用交换器或多个目标时，还要验证路由拓扑，未退回只能说明有路可走。
- **消费**　publisher confirm 与 consumer ACK 相互独立。手动确认在业务提交后用收到投递的同一 channel 和 delivery tag 执行 `basicAck(tag, false)`。tag 仅在通道内有效。并行处理避免用 multiple 批量确认尚未完成的低序号消息。Spring AMQP 的 AUTO 由容器管理，不能等同协议层自动确认，核实异常是否被吞掉或异步工作是否提前返回。
- **失败**　按处理并发与内存控制 prefetch。临时失败可进入有上限的延迟重试，避免 requeue 热循环。拒绝且不重排在没有可用 DLX 时可能丢失。核对死信路由和目标可用性，默认死信转发存在失败窗口。需要更强保障时核实队列类型与至少一次死信配置，或先可靠转存再确认原消息。
- **例子**　发布时绑定缺失，先收到 return 后收到 confirm ACK。保留待处理事件，修复路由后按原 ID 重投。连接丢失导致 confirm 未知时同样防重复。

核对 [确认与退回](https://www.rabbitmq.com/docs/confirms)、[可靠性](https://www.rabbitmq.com/docs/reliability) 和 [死信转发安全性](https://www.rabbitmq.com/docs/dlx)。

## RocketMQ · 交易事件、顺序和延时

- **发送**　区分客户端代际和 Topic 类型。检查同步发送结果或异步回调、超时、Broker 刷盘与复制配置。单向发送缺少发送确认。定时消息核实允许时间范围，消费时再次校验订单状态，防止已支付订单被超时取消。
- **事务消息**　先发送半消息，再执行本地事务，按持久化的事务结果提交或回滚消息。二次确认丢失时，回查程序用稳定业务身份核实这笔事务的真实结果，不能只看当前订单是否仍处于原状态。未知按版本协议处理，关注回查上限和补偿。此机制不覆盖下游消费事务。
- **消费**　5.x PushConsumer 在业务提交后返回成功，失败按客户端约定返回失败或抛出异常。SimpleConsumer 在不可见期内完成后显式 ACK，长任务评估调整不可见时间，超期可能重投。旧版客户端按对应监听器返回值与消费模式处理，不套用其他版本的 API。
- **顺序**　5.x FIFO 用实体标识划分消息组，保证同组生产顺序和顺序消费。并发生产者不能仅靠同一组建立业务先后。失败时明确同组后续是否阻塞、如何处理缺口、最大重试与死信订阅。事务、延时和 FIFO 的组合能力按实际产品核实。

核对 [事务消息](https://rocketmq.apache.org/docs/featureBehavior/04transactionmessage/)、[消费重试](https://rocketmq.apache.org/docs/featureBehavior/10consumerretrypolicy/) 和 [FIFO 约束](https://rocketmq.apache.org/docs/featureBehavior/03fifomessage/)。

## Redis Streams · 轻量消费组

- **发送**　`XADD` 返回流条目 ID，按部署核对持久化、复制、内存淘汰和故障切换的丢失窗口。再次写入可能得到新 ID，事件内仍携带稳定业务身份。临时 Pub/Sub 订阅离线会漏收，不能作为可靠补投机制。
- **消费**　用 `XREADGROUP` 领取，提交后对确切条目执行 `XACK` 并核对结果。ACK 移除该组的待处理记录，不等于删除流内容。不要在要求恢复的路径使用 NOACK。仅取新消息不能处理遗留的 pending。
- **恢复**　监控 `XPENDING`、最老年龄和投递次数。按版本用 `XAUTOCLAIM` 或 `XCLAIM` 接管超时条目。空闲阈值考虑正常最长处理时间，原消费者可能恢复，并发执行仍需幂等。按最慢组和恢复窗口设置保留策略，防止流裁剪后待处理 ID 已无正文。超限消息可靠隔离后才确认。

核对 [XACK](https://redis.io/docs/latest/commands/xack/)、[XAUTOCLAIM](https://redis.io/docs/latest/commands/xautoclaim/) 和 [Pub/Sub 投递语义](https://redis.io/docs/latest/develop/pubsub/)。
