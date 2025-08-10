import java.util.Map;

public class HashMap {
	public static void main(String[] args) {
	Map p=new java.util.TreeMap<>();//it provides elements in sorted order
	p.put("ram",200);
	p.put("swaraa", 300);
	p.put("preru", 150);
	System.out.println(p);
		
		
		Map m1=new java.util.HashMap<>();//insertion order is not maintained
		m1.put("ram",200);
		m1.put("swaraa", 300);
		m1.put("preru", 150);
		System.out.println(m1);
		
		
		Map m=new java.util.LinkedHashMap<>();//insertion order is maintained
		m.put("ram",200);
		m.put("swaraa", 300);
		m.put("preru", 150);
		System.out.println(m);
		System.out.println(m.get("swaraa"));
		System.out.println(m.containsKey("ram"));
		System.out.println(m.containsValue(400));
		System.out.println(m.get("preru"));
		
		
		
	}

}

