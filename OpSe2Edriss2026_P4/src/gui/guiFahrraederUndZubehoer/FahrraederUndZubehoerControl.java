package gui.guiFahrraederUndZubehoer;
import business.FahrraederModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonEdriss;

public class  FahrraederUndZubehoerControl implements ObserverVonEdriss{
	private FahrraederUndZubehoerView
		fahrraederUndZubehoerView;
private FahrraederModel fahrraederModel;
public FahrraederUndZubehoerControl(Stage primaryStage){
		this.fahrraederModel = FahrraederModel.getInstance(); 		
		this.fahrraederModel.addObserverVonEdriss(this);
	this.fahrraederUndZubehoerView 
	 	= new FahrraederUndZubehoerView(this, primaryStage,fahrraederModel);
}
@Override
public void updateVonEdriss() {
	// TODO Auto-generated method stub
	fahrraederUndZubehoerView.zeigeFahrraederAn();
	fahrraederUndZubehoerView.zeigeInformationsfensterAn("Meldung");;
}


}
