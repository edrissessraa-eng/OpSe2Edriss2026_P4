package gui;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import business.FahrraederModel;
import business.Fahrrad;
import javafx.stage.Stage;
import ownUtil.ObserverVonEdriss;

public class FahradControl implements ObserverVonEdriss {
	private FahrraederModel fModel;
	private FahradView fView;
	
	public FahradControl(Stage primaryStage) {
		this.fModel=FahrraederModel.getInstance();
		this.fModel.addObserverVonEdriss(this);
		this.fView=new FahradView(this, primaryStage, fModel);
	}
	
		
	
	public void nehmeFahrradAuf(){
	try{ 
		this.fModel.addFahrrad(new Fahrrad(
			fView.getTxtName().getText(), 
			fView.getTxtRahmennummer().getText(),
			fView.getTxtFahrradtyp().getText(),
			fView.getTxtDamenHerrenKinder().getText().charAt(0),
		    fView.getTxtGroessen().getText().split(";")));
		
		fView.zeigeInformationsfensterAn("Das Fahrrad wurde aufgenommen!");
   	}
   	catch(Exception exc){
   		fView.zeigeFehlermeldungsfensterAn(exc.getMessage());
 	}
}
	public void schreibeFahrraederInCsvDatei() {
		try {
			this.fModel.schreibeFahrraederInCsvDatei();
   			fView.zeigeInformationsfensterAn(
	   			"Die Fahrraeder wurden gespeichert!");
		}	
		catch(IOException exc){
			fView.zeigeFehlermeldungsfensterAn(
				"IOException beim Speichern!");
		}
		catch(Exception exc){
			fView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Speichern!");
		}
	}
	public void leseAusDatei(String typ){
    	try {
    		if("csv".equals(typ)){
    		this.fModel.leseAusDatei(typ);
    		fView.zeigeInformationsfensterAn(
  	  	   			"Das Fahrrad wurde gelesen!");
    		}else if ("txt".equals(typ)) {
    			this.fModel.leseAusDatei(typ);
    			fView.zeigeInformationsfensterAn(
      	  	   			"Das Fahrrad wurde gelesen!");
			} 
    		else{
	   			fView.zeigeInformationsfensterAn(
		   				"Noch nicht implementiert!");
		   		}
    		}catch(IOException exc){
    			fView.zeigeFehlermeldungsfensterAn(
    					"IOException beim Lesen!");
    			exc.printStackTrace();
    			}
    			catch(Exception exc){
    				this.fView.zeigeFehlermeldungsfensterAn(
    					"Unbekannter Fehler beim Lesen!");
    			}
    	}



	@Override
	public void updateVonEdriss() {
		// TODO Auto-generated method stub
	fView.zeigeFahrraederAn();
		fView.zeigeInformationsfensterAn("erfolgreich!");
		
	}

}
