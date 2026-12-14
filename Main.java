public class Main {
    public static void main(String[] args) {
        Garage garage = new Garage();
        garage.add(new Car("А101АА16", "Kia Rio", 2021, 54000, true));
        garage.add(new Car("В202ВВ16", "Lada Vesta", 2024, 8000, false));
        garage.add(new Car("Е303ЕЕ16", "Kia Rio", 2020, 62000, true));
        garage.add(new Car("К404КК16", "Lada Vesta", 2025, 12000, true));
        garage.add(new Car("М505ММ16", "Skoda Rapid", 2022, 31000, true));

        System.out.println("Автопарк:");
        garage.getAll().forEach(System.out::println);
        garage.findByPlate("А101АА16").ifPresent(car -> System.out.println("Найден: " + car));
        System.out.println("Свободные после 2020 года: " + garage.availablePlatesNewerThan(2020));
        garage.groupByModel().forEach((model, cars) -> System.out.println(model + ": " + cars));

        try {
            new Car("О606ОО16", "Kia Rio", 2022, -1, true);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            garage.add(new Car("А101АА16", "Skoda Rapid", 2023, 15000, true));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Удалён: " + garage.remove("Е303ЕЕ16"));
        System.out.println("Повторное удаление: " + garage.remove("Е303ЕЕ16"));
        System.out.println("Осталось машин: " + garage.getAll().size());
    }
}
