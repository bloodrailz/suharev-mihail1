public class Main {

    static int callAll(CallCapable[] devices) {
        int ok = 0;
        for (CallCapable device : devices) {
            if (device.makeCall()) {
                ok++;
            }
        }
        return ok;
    }

    static int photoAll(PhotoCapable[] devices) {
        int ok = 0;
        for (PhotoCapable device : devices) {
            if (device.takePhoto()) {
                ok++;
            }
        }
        return ok;
    }

    static void printCharges(Phone[] phones) {
        for (Phone phone : phones) {
            System.out.println("  " + phone.getModel() + ": заряд " + phone.getCharge());
        }
    }

    public static void main(String[] args) {
        BasicPhone basic = new BasicPhone("Basic X", 35);
        EcoPhone eco = new EcoPhone("Eco Y", 20);
        Phone[] phones = {basic, eco};

        System.out.println("=== 1. Два телефона ===");
        basic.printInfo();
        eco.printInfo();

        System.out.println("\n=== 2. Один объект через разные ссылки ===");
        Phone p = basic;
        CallCapable c = basic;
        PhotoCapable f = basic;
        System.out.println("Звонок через CallCapable: " + c.makeCall());
        System.out.println("Фото через PhotoCapable: " + f.takePhoto());
        System.out.println("Заряд через Phone: " + p.getCharge());
        System.out.println("Один и тот же объект: " + (p == c && c == f && f == basic));

        System.out.println("\n=== 3. Массивы ===");
        CallCapable[] callers = {basic, eco};
        PhotoCapable[] shooters = {basic, eco};
        System.out.println("Размеры массивов: " + callers.length + " и " + shooters.length);

        System.out.println("\n=== 4. Общие методы ===");
        System.out.println("Успешных звонков: " + callAll(callers));
        System.out.println("Успешных фото: " + photoAll(shooters));
        printCharges(phones);

        System.out.println("\n=== 5. Нехватка заряда ===");
        for (Phone phone : phones) {
            int calls = 0;
            while (((CallCapable) phone).makeCall()) {
                calls++;
            }
            int photos = 0;
            while (((PhotoCapable) phone).takePhoto()) {
                photos++;
            }
            int before = phone.getCharge();
            boolean failedCall = ((CallCapable) phone).makeCall();
            boolean failedPhoto = ((PhotoCapable) phone).takePhoto();
            System.out.println(phone.getModel() + ": звонков подряд " + calls
                    + ", затем фото подряд " + photos + ", остаток " + before);
            System.out.println("  неудачный звонок: " + failedCall
                    + ", неудачное фото: " + failedPhoto
                    + ", заряд после отказов: " + phone.getCharge()
                    + ", не изменился: " + (before == phone.getCharge()));
        }

        System.out.println("\n=== 6. Зарядка ===");
        for (Phone phone : phones) {
            phone.recharge(30);
        }
        printCharges(phones);
        System.out.println("Успешных звонков: " + callAll(callers));
        System.out.println("Успешных фото: " + photoAll(shooters));
        printCharges(phones);

        System.out.println("\n=== 7. Зарядка выше 100 ===");
        for (Phone phone : phones) {
            phone.recharge(500);
        }
        printCharges(phones);
        System.out.println("Успешных звонков: " + callAll(callers));
        System.out.println("Успешных фото: " + photoAll(shooters));
        printCharges(phones);
    }
}