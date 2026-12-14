package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import ownUtil.ObservableVonEdriss;
import ownUtil.ObserverVonEdriss;



public class FahrraederModel implements ObservableVonEdriss{
	ArrayList<ObserverVonEdriss>observers=new ArrayList<ObserverVonEdriss>(); 
	private static FahrraederModel fModel;
	
	private FahrraederModel() {
		
	}
	public static FahrraederModel getInstance() {
		if(fModel==null) {
			fModel=new FahrraederModel();
		}
		return fModel;
	}


	private ArrayList<Fahrrad> fahrrad=new ArrayList<Fahrrad>();
	

	public ArrayList<Fahrrad> getFahrrad() {
		return fahrrad;
	}

	public void addFahrrad(Fahrrad fahrrad) {
		this.fahrrad.add(fahrrad);
		notifyObserverVonEdriss();
	}
	
	public void schreibeFahrraederInCsvDatei() throws IOException{
		BufferedWriter aus 
		= new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
		for (Fahrrad fahrrad2 : fahrrad) {
			aus.write(fahrrad2.gibFahrradZurueck(';'));
		}
	
	aus.close();
	}
	
	
	public void leseAusDatei(String typ)throws IOException{
    	
      		
      			BufferedReader ein = new BufferedReader(new FileReader("Fahrrad.csv"));
      			String[] zeile = ein.readLine().split(";");
      			this.fahrrad.add( new Fahrrad(zeile[0], 
      				zeile[1], 
      				zeile[2], 
      				zeile[3].charAt(0), 
      				zeile[4].split("_")));
      				ein.close();
      	  		notifyObserverVonEdriss();	
      		
       
		}
	@Override
	public void addObserverVonEdriss(ObserverVonEdriss obs) {
		// TODO Auto-generated method stub
		this.observers.add(obs);
		
	}
	@Override
	public void removeObserverVonEdriss(ObserverVonEdriss obs) {
		// TODO Auto-generated method stub
		this.observers.remove(obs);

		
	}
	@Override
	public void notifyObserverVonEdriss() {
		// TODO Auto-generated method stub
		for (ObserverVonEdriss observerVonEdriss : observers) {
			observerVonEdriss.updateVonEdriss();
		}
		
	}
		
	

}
