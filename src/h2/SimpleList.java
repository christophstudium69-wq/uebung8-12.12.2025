package h2;

public class SimpleList {
	public Node head;

    // Kopfknoten erzeugen
    public SimpleList() {
        head = new Node(Integer.MIN_VALUE);  // Dummy-Wert
        head.next = null;
    }

    // Liefert den ersten echten Knoten oder null
    public Node getFirst() {
        return head.next;    // kann null sein
    }

    // Liefert den letzten Knoten oder null
    public Node getLast() {
        if (head.next == null) {
            return null; // Liste leer
        }

        Node current = head.next;

        while (current.next != null) {
            current = current.next;
        }

        return current;
    }

    // Neuen Wert ans Ende anfügen
    public void append(int newValue) {

        Node newNode = new Node(newValue);

        // Wenn Liste leer -> nächster von head ist neuer Knoten
        if (head.next == null) {
            head.next = newNode;
            return;
        }

        // sonst: letzten Knoten suchen
        Node last = getLast();
        last.next = newNode;
    }

    // Ersten Knoten mit bestimmtem value finden
    public Node findFirst(int value) {

        Node current = head.next;

        while (current != null) {
            if (current.value == value) {
                return current;
            }
            current = current.next;
        }

        return null;
    }

    // Nach preValue einfügen
    public boolean insertAfter(int preValue, int newValue) {

        Node target = findFirst(preValue);

        if (target == null) {
            return false;
        }

        Node newNode = new Node(newValue);
        newNode.next = target.next;
        target.next = newNode;

        return true;
    }

    // Ersten Knoten mit value löschen
    public boolean delete(int value) {

        Node prev = head;
        Node curr = head.next;

        while (curr != null) {
            if (curr.value == value) {
                // löschen: prev.next soll über curr hinwegzeigen
                prev.next = curr.next;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }

        return false;
    }

    // Hilfsmethode für Ausgabe
    public void printList() {
        Node current = head.next;
        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) System.out.print(", ");
            current = current.next;
        }
        System.out.println();
    }

}
