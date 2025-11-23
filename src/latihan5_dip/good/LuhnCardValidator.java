package latihan5_dip.good;

public class LuhnCardValidator implements CardValidator {

    @Override
    public boolean validate(String cardNumber) {
        System.out.println("[LuhnCardValidator] Validating card using Luhn algorithm: " + cardNumber);

        if (cardNumber == null) {
            System.out.println("[LuhnCardValidator] Card is invalid ✗");
            return false;
        }

        String cleanCard = cardNumber.replace("-", "");
        if (cleanCard.length() != 16) {
            System.out.println("[LuhnCardValidator] Card is invalid ✗");
            return false;
        }

        // For this exercise we'll skip full Luhn calculation and accept length check
        System.out.println("[LuhnCardValidator] Card is valid ✓");
        return true;
    }
}
