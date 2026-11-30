import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int T=sc.nextInt();
		while(T-->0){
		    int N=sc.nextInt();
		    int M=sc.nextInt();
		    int[] F=new int[N];
		    int[] C=new int[M];
		    
		    for(int i=0;i<N;i++){
		        F[i]=sc.nextInt();
		    }
		    for(int i=0;i<M;i++){
		        C[i]=sc.nextInt();
		    }
		    int channel=1;
		    int switches=0;
		    int i=0,j=0;
		    while(i<N&j<M){
		        if(F[i]<C[j]){
		            if(channel!=1){
		                channel=1;
		                switches++;
		            }
		            i++;
		        }else{
		            if(channel!=2){
		                channel=2;
		                switches++;
		            }
		            j++;
		        }
		    }
		    System.out.println(switches);
		}
		
	}
}
