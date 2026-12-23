 /*
   E
   dEd
  CdEdC
 bCdEdCb
AbCdEdCbA
*/
class example1{
public static void main (String[] args){

for(int i=5; i>=1; i--){
for (int spc=i; spc > 1; spc--){
System.out.print (" ");
}
for (int j=i; j<=5; j++){
if (j%2==0){
System.out.print( (char) (96+j));
}
else{
System.out.print ((char) (64+j));
 }
}

for(int k=5-1; k>=i; k--){
if(k%2 ==0){

System.out.print ((char) (96+k));
}

else{
System.out.print( (char) (64+k));
 }
}
System.out.println();
    }
  }
}




