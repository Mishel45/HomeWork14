//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Уважаемый наставник представляю твоему вниманию домашнее задание " + "к уроку за " +
                "18 марта 2026г. ");
        System.out.println();

        System.out.println("Задача №1 ");
        Author alexPushkin = new Author("Александр", "Пушкин");
        Author mihLermontov = new Author("Михаил", "Лермонтов");

        Book onegin = new Book("Евгений Онегин", alexPushkin, 1856);
        Book beleetParus = new Book("Белеет парус одинокий", mihLermontov, 1788);

        System.out.println("Автор: " + onegin.getNameAuthor() + ". Книга: " + onegin.getTitle() + ", издание - " + onegin.getYear() + " года");
        System.out.println("Автор: " + beleetParus.getNameAuthor() + ". Книга: " + beleetParus.getTitle() + ", издание - " + beleetParus.getYear() + " года");
        onegin.setYear(1999);
        System.out.println();
        System.out.println("Автор: " + onegin.getNameAuthor() + ". Книга: " + onegin.getTitle() + ", издание - " + onegin.getYear() + " года");

        System.out.println();
        System.out.println("Это было не просто....");


    }
}