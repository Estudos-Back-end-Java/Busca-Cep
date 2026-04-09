import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite seu cep: ");
        String cep = sc.nextLine();
        ProcuraCep procuraCep = new ProcuraCep();
        try
        {
            Endereco nomeEndereco = procuraCep.buscaCep(cep);
            System.out.println(nomeEndereco);
            GeradorDeHistorico geradorDeHistorico = new GeradorDeHistorico();
            geradorDeHistorico.SalvaJson(nomeEndereco);

        }catch (RuntimeException | IOException e){
            System.out.println(e.getMessage());
            System.out.println("Finalizando a aplicação");

        }



    }
}