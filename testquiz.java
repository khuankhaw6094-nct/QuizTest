public class testquiz {
    @Test
    public void testMAP() {
        assertEquals(116.7, new quiz().calculatemap(150, 100), 0.01);
    }
}