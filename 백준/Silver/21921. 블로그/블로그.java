import java.util.*;

public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        
        int n=sc.nextInt();
        int x=sc.nextInt();
        int num[]=new int[n];
        int sum[]=new int[n];
        
        for(int i=0;i<n;i++){
            num[i]=sc.nextInt();
        }
        int cnt=1;
        
        sum[0]=num[0];
        
        for(int i=1;i<n;i++){
            sum[i]=sum[i-1]+num[i];
        }
        int max=sum[x-1];
        for(int i=1;i<=n-x;i++){
            int temp=sum[i+x-1]-sum[i-1];
            if(temp>=max){
                if(temp==max)cnt++;
                else cnt=1;
                max=temp;

            }
        }

        if(max==0){
            System.out.println("SAD");
        }
        else{
            System.out.println(max);
            System.out.println(cnt);
        }

    }
}