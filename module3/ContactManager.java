import java.util.*; 
 
public class ContactManager { 
 
    public static void main(String[] args) { 
 
        HashMap<String, Contact>  contacts= new HashMap<>(); 
 
        // Step 4: add contacts here 
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Xaldan Gombo", new Contact("Xaldan Gombo", "+1 202 419 0103"));
        contacts.put("Oriun Chogchig", new Contact("Oriun Chogchig", "+1 319 419 3322"));
        contacts.put("James Cane", new Contact("James Cane", "+1 619 555 0000"));
        contacts.put("Steve Nash", new Contact("Steve Nash", "+1 317 414 2123"));
        // Step 5: look up a contact 
        ;
        if(contacts.get("Ada Lovelace") != null){
            System.out.println(contacts.get("Ada Lovelace"));
        } else {
            System.out.println("Contact not found");
        }
        
        if(contacts.get("Arigun Kabal") != null){
            System.out.println(contacts.get("Arigun Kabal"));
        } else {
            System.out.println("Contact not found");
        }
        // Step 6: print sorted list 
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName())); 
        System.out.println("====== ALL CONTACTS ======"); 
        for (Contact contact : sorted) {
            System.out.println("Name - "+contact.getName()+"Phone - "+contact.getPhone());
        }
    } 


}
