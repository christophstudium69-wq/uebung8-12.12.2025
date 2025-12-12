package h2;

public class H2_main {
	public static void main(String[] args) {
		SimpleList myList = new SimpleList();

	        myList.append(12); {
	        myList.append(45);
	        myList.append(66);
	        myList.append(12);
	        myList.append(45);
	        myList.append(60);

	        System.out.print("Liste nach append: ");
	        myList.printList();   // 12,45,66,12,45,60

	        System.out.println("\ninsertAfter(45, 4):");
	        myList.insertAfter(45, 4);
	        myList.printList();   // 12,45,4,66,12,45,60

	        System.out.println("\nfindFirst(45):");
	        Node found = myList.findFirst(45);
	        System.out.println("Gefunden: " + found.value); // zweiter Knoten

	        System.out.println("\ndelete(45):");
	        myList.delete(45);
	        myList.printList();   // 12,4,66,12,45,60
	    }
	}
	}
