module Immitator {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.naming;
    requires java.sql;

    opens com.student to javafx.fxml, org.hibernate.orm.core;
    exports com.student;
}
