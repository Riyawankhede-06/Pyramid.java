 /*  E
   EdE
  EdCdE
 EdCbCdE
EdCbAbCdE

*/
class example3{
public static void main (String[] args){

int N=5;
for(int i=N; i>=1; i--){
for(int spc=1; spc <i; spc++){
System.out.print( " ");
}

for(int j=N; j>=i; j--){
if(j%2 ==1){
System.out.print((char)(j+64));
}
else{
System.out.print((char)(j+96));
}
}
for(int k=i; k<N; k++){
if((k+1) %2 ==1){
System.out.print ((char)(k+1+64));
}
else{
System.out.print((char)(k+1+96));
}
}
System.out.println();
       
      }
   }
  }
