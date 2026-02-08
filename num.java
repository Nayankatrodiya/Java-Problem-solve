public class num {
    public static void main(String[] args) {
        
        int value=0;

        for (int i=0 ;i<=4 ;i++){
           for(int j=0 ;j<=4 ;j++){
            for (int k=0;k<=4 ;k++){


                if (k!=i && k!=j && i!=j){
                    value++;

                  
                  System.out.println  ( i + " "+ j + " "+  k );
                }
            }
           }
        }

           System.out.println("thotel num of three digit is :"+ value);

        }
    }
    
