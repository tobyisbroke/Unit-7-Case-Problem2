public class Rental
{
    public final static int MINUTES_IN_HOUR = 60;
    public final static int HOURLY_RATE = 40;
    public final static int MAX_EXTRA_MINUTES_CHARGED = 40;
    public final static String DEFAULT_CONTRACT_NUMBER = "A000";
    public final static String DEFAULT_PHONE = "0000000000";
    public final static int PHONE_LENGTH = 10;

    private String contractNumber;
    private int hours;
    private int extraMinutes;
    private int price;
    private String phoneNumber = DEFAULT_PHONE;

    public Rental()
    {
        this(DEFAULT_CONTRACT_NUMBER, 0);
    }
    public Rental(String contractNumber, int minutes)
    {
        setContractNumber(contractNumber);
        setHoursAndMinutes(minutes);
    }

    public void setContractNumber(String contractNumber)
    {
        if (isValidContractNumber(contractNumber))
        {
            this.contractNumber = Character.toUpperCase(contractNumber.charAt(0))
                + contractNumber.substring(1);
        }
        else
        {
            this.contractNumber = DEFAULT_CONTRACT_NUMBER;
        }
    }

    private boolean isValidContractNumber(String contractNumber)
    {
        if (contractNumber == null || contractNumber.length() != 4)
        {
            return false;
        }
        if (!Character.isLetter(contractNumber.charAt(0)))
        {
            return false;
        }
        for (int i = 1; i < contractNumber.length(); i++)
        {
            if (!Character.isDigit(contractNumber.charAt(i)))
            {
                return false;
            }
        }
        return true;
    }

    public void setHoursAndMinutes(int minutes)
    {
        hours = minutes / MINUTES_IN_HOUR;
        extraMinutes = minutes % MINUTES_IN_HOUR;
        if (extraMinutes <= MAX_EXTRA_MINUTES_CHARGED)
        {
            price = hours * HOURLY_RATE + extraMinutes;
        }
        else
        {
            price = hours * HOURLY_RATE + MAX_EXTRA_MINUTES_CHARGED;
        }
    }

    public void setPhoneNumber(String phone)
    {
        phoneNumber = DEFAULT_PHONE;
        if (phone == null)
        {
            return;
        }
        StringBuilder digits = new StringBuilder();
        for (int i = 0; i < phone.length(); i++)
        {
            char c = phone.charAt(i);
            if (Character.isDigit(c))
            {
                digits.append(c);
            }
            else if (c != ' ' && c != '-' && c != '.' && c != '(' && c != ')')
            {
                return;
            }
        }
        if (digits.length() == PHONE_LENGTH)
        {
            phoneNumber = digits.toString();
        }
    }

    public String getContractNumber()
    {
        return contractNumber;
    }

    public int getHours()
    {
        return hours;
    }

    public int getExtraMinutes()
    {
        return extraMinutes;
    }

    public int getPrice()
    {
        return price;
    }

    public String getPhoneNumber()
    {
        return "(" + phoneNumber.substring(0, 3) + ") "
            + phoneNumber.substring(3, 6) + "-"
            + phoneNumber.substring(6);
    }
}