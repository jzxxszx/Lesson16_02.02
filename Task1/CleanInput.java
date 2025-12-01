package Task1;


public class CleanInput {
    public String fixString(String str) {
        if (str.isBlank() || str.trim().isBlank()){
            return "Вы ничего не ввели!";
        }
        else {
            return str.trim();
        }
    }
}
