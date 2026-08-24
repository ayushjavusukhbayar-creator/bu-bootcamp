import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach; 
 
public class ContactTest { 
 
    private Contact contact; 
    @BeforeEach
  void setUp() {
    contact = new Contact("Ada Lovelace", "+1 617 555 0101");
  } 

  @Test 
  void toString_containsBothFields1() {  
    assertTrue(contact.toString().contains("Ada Lovelace"));
    assertTrue(contact.toString().contains("+1 617 555 0101"));
  } 
 
  @Test
  void constructor_setsPhoneCorrectly() { 
    assertEquals("+1 617 555 0101", contact.getPhone()); 
  } 
 
   @Test 
  void constructor_setsNameCorrectly() {  
    assertEquals("Ada Lovelace", contact.getName()); 
  } 
 
  @Test
  void toString_containsName() {  
    assertTrue(contact.toString().contains("Lovelace"));
  } 
 
  @Test
  void toString_containsPhone() {
    assertTrue(contact.toString().contains("555 0101"));
  }

  @Test
void testContactIndependence_changingOneDoesNotAffectOther() {

    Contact contact1 = new Contact("John Doe", "123 456 7890");
    Contact contact2 = new Contact("John Doe", "123 456 7890");

    contact1.setPhone("999 999 9999");
    
    assertEquals("123 456 7890", contact2.getPhone(), 
        "Modifying contact1 should not alter contact2's phone number.");
    
    assertEquals("999 999 9999", contact1.getPhone());
}
} 
