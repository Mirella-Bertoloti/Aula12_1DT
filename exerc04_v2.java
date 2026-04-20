import static java.lang.IO.*;

void main(){
    int soma = 0;
    int i = 1;
    do {
        soma += i;
        i++;
    }while(i <= 50);
    IO.println("A soma de 1 a 50 é: " + soma);
}