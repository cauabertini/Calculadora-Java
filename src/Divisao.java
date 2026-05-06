public class Divisao implements OperacaoMatematica{
    @Override
    public int calcula(int a, int b) {
        if (b != 0){
            return (a/b);
        }
        else {
            return 0;
        }
    }
}
