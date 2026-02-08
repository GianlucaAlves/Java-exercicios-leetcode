
public class AddTwoNumbers {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
        AddTwoNumbers atn = new AddTwoNumbers();
        ListNode resultado = atn.addTwoNumbers(l1, l2);
        while(resultado != null){
            System.out.print(resultado.val + " ");
            resultado = resultado.next;
        }
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode inicio = new ListNode(0);
    ListNode atual = inicio;
    int excedente = 0;

    while (l1 != null || l2 != null) {
        int x = (l1 != null) ? l1.val : 0;
        int y = (l2 != null) ? l2.val : 0;
        
        int soma = excedente + x + y;
        excedente = soma / 10; 
        
        atual.next = new ListNode(soma % 10); 
        atual = atual.next; 
        
        if (l1 != null) l1 = l1.next;
        if (l2 != null) l2 = l2.next;
    }
    
    if (excedente > 0) {
        atual.next = new ListNode(excedente);
    }
    
    return inicio.next;
}

}
