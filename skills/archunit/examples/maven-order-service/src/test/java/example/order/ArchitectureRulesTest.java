package example.order;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Test;
import java.util.Set;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

class ArchitectureRulesTest {
    private static final JavaClasses PRODUCTION = new ClassFileImporter()
        .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
        .importPackages("example.order");

    @Test void importCoverage() {
        assertEquals(Set.of("example.order.web.OrderController",
            "example.order.application.OrderService", "example.order.domain.Order",
            "example.order.infrastructure.JdbcOrderRepository"),
            PRODUCTION.stream().map(c -> c.getName()).collect(Collectors.toSet()),
            "Import coverage must include all four production classes and no tests");
    }

    @Test void webMustNotDependOnInfrastructure() {
        noClasses().that().resideInAPackage("example.order.web..")
            .should().dependOnClassesThat().resideInAPackage("example.order.infrastructure..")
            .as("ARCH-JAVA-001 web must not depend on infrastructure")
            .check(PRODUCTION);
    }

    @Test void domainMustRemainPure() {
        classes().that().resideInAPackage("example.order.domain..")
            .should().onlyDependOnClassesThat()
            .resideInAnyPackage("example.order.domain..", "java..")
            .as("ARCH-JAVA-002 domain depends only on domain and Java standard library")
            .check(PRODUCTION);
    }
}
