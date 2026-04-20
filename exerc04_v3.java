import static java.lang.IO.*;

void main(){
    int soma = 0;
    for(int i = 1; i <=50; i++){
        soma += i;
    }
    IO.println("A soma de 1 a 50 é: " + soma);
}