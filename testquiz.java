public class testquiz {
    @Test  
    public void T03(){
        assertEquals(116.7, new quiz().calculatemap(150, 100), 0.01);
    }
}