interface A{
    void hello();
}
public class enum_example{
    enum Week{
        Monday,Tuesday,Wednesday,Thusday,Friday,Saturday;
            void hello(){
                System.out.println("Say hello");
            }
        }
    public static void main(String[] args) {
        Week week;
        week=Week.Monday;
        for (Week day : Week.values()) {
            System.out.println(day);
            System.out.println(day.ordinal());
            
        }
        System.out.println(week);
        System.out.println(week.ordinal());
        week.hello();
    }
}

