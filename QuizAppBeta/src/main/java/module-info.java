module com.pnb.quizappbeta {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.pnb.quizappbeta to javafx.fxml;
    exports com.pnb.quizappbeta;
}
