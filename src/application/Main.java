package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Main extends Application {
	@SuppressWarnings("unchecked")
	@Override
	public void start(Stage primaryStage) {
		try {
			// elements
			TabPane top = new TabPane();
			BorderPane borderp = new BorderPane();
			top.setMinSize(600, 10);
			VBox members = new VBox();
			VBox timerTab = new VBox();
			HBox upp = new HBox(top);
			borderp.setCenter(upp);
			HBox button = new HBox();
			Tab tab1 = new Tab("Members", members);
			Tab tab2 = new Tab("Timer", timerTab);
			top.getTabs().add(tab1);
			top.getTabs().add(tab2);

			// tab1
			TableView<Person> mList = new TableView<>();
			members.getChildren().add(mList);
			mList.setMinSize(600, 100);
			TableColumn<Person, String> column1 = new TableColumn<>("First Name");
			column1.setCellValueFactory(new PropertyValueFactory<>("firstName"));
			TableColumn<Person, String> column2 = new TableColumn<>("Last Name");
			column2.setCellValueFactory(new PropertyValueFactory<>("lastName"));
			TableColumn<Person, String> column3 = new TableColumn<>("Adress");
			column3.setCellValueFactory(new PropertyValueFactory<>("adress"));
			TableColumn<Person, String> column4 = new TableColumn<>("Phone Number");
			column4.setCellValueFactory(new PropertyValueFactory<>("pNumber"));
			mList.getColumns().add(column1);
			mList.getColumns().add(column2);
			mList.getColumns().add(column3);
			mList.getColumns().add(column4);

			// input
			Button mInfo = new Button("Add Information");
			mInfo.setPrefSize(110, 20);
			TextField fName = new TextField();
			fName.setMinSize(100, 0);
			fName.setPromptText("First Name");
			TextField lName = new TextField();
			lName.setMinSize(100, 0);
			lName.setPromptText("Last Name");
			TextField adress = new TextField();
			adress.setMinSize(100, 0);
			adress.setPromptText("Adress");
			TextField pNumber = new TextField();
			pNumber.setMinSize(100, 0);
			pNumber.setPromptText("Phone Number");
			members.getChildren().add(button);
			button.getChildren().addAll(fName, lName, adress, pNumber, mInfo);
			button.setAlignment(Pos.CENTER_LEFT);
			button.setSpacing(10);
			button.setPadding(new Insets(7, 0, 5, 5));

			// actions
			// Text output = new Text();
			mInfo.setOnAction(e -> {
				try {
					int number = Integer.parseInt(pNumber.getText());
					mList.getItems().add(new Person(fName.getText(), lName.getText(), adress.getText(), number));

				} catch (Exception expetion) {

				}
			});

			// tab2
			VBox timer = new VBox();
			VBox timerBottom = new VBox();
			Text timeCounter = new Text("0.0");
			timeCounter.setFont(Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, 20));
			timer.setAlignment(Pos.CENTER);
			BorderPane timerDisplay = new BorderPane();
			timerTab.getChildren().add(timerDisplay);
			timerDisplay.setBottom(timerBottom);
			timerDisplay.setCenter(timer);
			timerDisplay.setPrefHeight(400);
			Stopwatch stopWatch = new Stopwatch(timeCounter);
			Separator line = new Separator(Orientation.HORIZONTAL);
			line.setMinSize(750, 0);
			HBox buttons = new HBox();
			HBox graphicLine = new HBox();
			Button timerStart = new Button("Start");
			timerStart.setPrefSize(110, 20);
			timerStart.setOnAction(e -> {
				stopWatch.start();
			});
			Button timerStop = new Button("Stop");
			timerStop.setPrefSize(110, 20);
			timerStop.setOnAction(e -> {
				stopWatch.stop();
			});
			Button timerReset = new Button("Reset");
			timerReset.setPrefSize(110, 20);
			timerReset.setOnAction(e -> {
				stopWatch.reset();
			});
			timer.getChildren().add(timeCounter);
			graphicLine.getChildren().add(line);
			graphicLine.setAlignment(Pos.BOTTOM_CENTER);
			timerBottom.getChildren().addAll(graphicLine, buttons);
			timerBottom.setAlignment(Pos.BOTTOM_CENTER);
			buttons.getChildren().addAll(timerStart, timerStop, timerReset);
			buttons.setSpacing(10);
			buttons.setAlignment(Pos.BOTTOM_CENTER);
			buttons.setPadding(new Insets(5, 0, 5, 0));


			// layout
			Scene scene = new Scene(borderp, 755, 400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}
