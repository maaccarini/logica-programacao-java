import java.util.Calendar;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        relationals_operators rOperators = new relationals_operators();

        rOperators.MakeOperations();

        Calendar cl = Calendar.getInstance(); 
        final int ANO = cl.get(Calendar.YEAR); //Obter ano atual.
        String Mes = "";
        Scanner scn = new Scanner(System.in);
        int NumeroMesAno = scn.nextInt();

        if (NumeroMesAno == 1) {
            Mes = "Janeiro";
        }
        else if(NumeroMesAno == 2){
            Mes = "Fevereiro"; 
        }
        else if(NumeroMesAno == 3){
            Mes = "Março";
        }
        else if(NumeroMesAno == 4){
            Mes = "Abril";
        }
        else if(NumeroMesAno == 5){
            Mes = "Maio";
        }
        else if(NumeroMesAno == 6){
            Mes = "Junho";
        }
        else if(NumeroMesAno == 7){
            Mes = "Julho";
        }
        else if(NumeroMesAno == 8){
            Mes = "Agosto";
        }
        else if(NumeroMesAno == 9){
            Mes = "Setembro";
        }
        else if(NumeroMesAno == 10){
            Mes = "Outubro";
        }
        else if(NumeroMesAno == 11){
            Mes = "Novembro";
        }
        else if(NumeroMesAno == 12){
            Mes = "Dezembro";
        }
        else{
            Mes = "Mês não encontrado ou não corresponde seu valor.";
        }

        boolean MesEncontrado = (!Mes.equals("Mês não encontrado ou não corresponde seu valor."));
        boolean MesFerias = (Mes.equals("Janeiro") || Mes.equals("Julho") || Mes.equals("Dezembro"));

        System.out.println(Mes + " " + ANO);

        if (MesFerias && MesEncontrado) {
            System.out.println("Férias.");
        }

        
        String DiaSemana = scn.next();
        switch (DiaSemana) {
            case "1":
                System.out.print(DiaSemana + " Certo");
                break;
            case "2":
                System.out.print(DiaSemana + " Certo");
                break;
            case "3":
                System.out.print(DiaSemana + " Certo");
                break;
            case "4":
                System.out.print(DiaSemana + " Errado");
                break;
            case "5":
                System.out.print(DiaSemana + " Talvez");
                break;
            default:
                System.out.print("Valor indefinido.");
                break;
        }

        scn.close();
    }
}
