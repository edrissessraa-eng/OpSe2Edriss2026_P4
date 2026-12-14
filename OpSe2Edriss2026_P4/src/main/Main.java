package main;


import gui.FahradControl;
import gui.guiFahrraederUndZubehoer.FahrraederUndZubehoerControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		
		new FahradControl(primaryStage);
		Stage fenster=new Stage();
		new FahrraederUndZubehoerControl(fenster);
	}	
	/* Testfall: Giant Revolt, 678, Gravelbike, Herren ,X,XL*/
	public static void main(String[] args){
		launch(args);
	}
}
