public class A{
    int p,q;
    int a=100;
    public void abc(int x, int y){
        if (x>y){
            int temp = x;
            x = y;
            y = temp;
        }
        int sum = (y*(y+1)/2)-(x*(x+1)/2)+x;
        System.out.println(sum);
    }
};
