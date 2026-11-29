public class stars {
    public static void main(String[] args){
    zoot(5);
    }
    public static void zoot(int num){
        for(int i = 0;i<num;i++){
            String form = " ".repeat(num-1-i) + "*".repeat(i*2+1);
            System.out.println(form);
        }
        for(int i = num-2;i>=0;i--){
            String form = " ".repeat(num-1-i) + "*".repeat(i*2+1);
            System.out.println(form);
        }
    
    }
}
