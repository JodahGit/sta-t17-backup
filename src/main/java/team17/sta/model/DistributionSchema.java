package team17.sta.model;

import java.util.ArrayList;
//Authors: Alex Benton
public class DistributionSchema {
	private ArrayList<Bin> bins;
	
	public DistributionSchema() {
		bins = new ArrayList<Bin>();
	}
	
	public boolean addBin(Bin bin) {
		if (!bins.contains(bin)) {
			bins.add(bin);
			return true;
		} else {
			return false;
		}
	}
	
	public int findBin(String grade) {
		for (int i = 0; i < bins.size(); ++i) {
			if (bins.get(i).isInBin(grade)) {
				return i;
			}
		}
		return -1;
	}
	
	public int getNumBins() {
		return bins.size();
	}

	public String getTitles() {
		String titles = String.format("%10s", "");
		for (Bin bin : bins) {
			titles += String.format(" %14s", bin.getBinTitle());
		}
		titles += String.format("%15s", "Num");
		return titles;
	}
	

}
