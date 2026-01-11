/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algoritmos.Parcial3;

/**
 *
 * @author 177263
 */
public class Matrix {
     public int[][] matrixMultiply(int[][] A, int[][] B) {
        //Matrix[nFilas][nColumnas]
        //if A.columns != B.rows
        if (A[0].length != B.length) {
            System.out.println("Incompatible dimensions");
            return null; // Retorna null en caso de dimensiones incompatibles
        }else {
            //let c be a new A.rows x B.columns matrix
            int[][] C = new int[A.length][B[0].length]; // Crear una nueva matriz C de dimensiones A.rows x B.columns
            //for i = 0 a A.rows
            for (int i = 0; i < A.length; i++) {
                //for j = 0 a B.columns
                for (int j = 0; j < B[0].length; j++) {
                    //Cij = 0
                    C[i][j] = 0; // Inicializar Cij en 0
                    //for k = 0 a A.columns
                    for (int k = 0; k < A[0].length; k++) {
                        // Cij = Cij + Aik*Bkj
                        C[i][j] += (A[i][k] * B[k][j]); 
                    }   
                }   
            }
            return C;
        }
    }
    
    
    public int[][] matrixChainOrderM(int[] p){
        int n = p.length -1;
        int[][]m = new int[n+1][n+1];
        int[][]s = new int[n+1][n+1];
        
        for(int i = 1; i<=n; i++){
            m[i][i] = 0;
        }
        
        for(int l=2; l<=n; l++){

            for (int i = 1; i <= n-l+1; i++){
                int j = i + l - 1;
                m[i][j] = Integer.MAX_VALUE;
                for(int k = i; k < j; k++){
                    int q = m[i][k] + m[k+1][j] + p[i-1] * p[k] * p[j];
                    if(q < m[i][j]){
                        m[i][j] = q;
                        s[i][j] = k;
                    }
                }
            }
        }
        
        return m;
    }
    
    public int[][] matrixChainOrderS(int[] p){
        int n = p.length -1;
        int[][]m = new int[n+1][n+1];
        int[][]s = new int[n+1][n+1];
        
        for(int i = 1; i<=n; i++){

            m[i][i] = 0;
        }
        
        for(int l=2; l<=n; l++){

            for (int i = 1; i <= n-l+1; i++){
                int j = i + l - 1;
                m[i][j] = Integer.MAX_VALUE;
                for(int k = i; k < j; k++){
                    int q = m[i][k] + m[k+1][j] + p[i-1] * p[k] * p[j];
                    if(q < m[i][j]){
                        m[i][j] = q;
                        s[i][j] = k;
                    }
                }
            }
        }
        
        return s;
    }
        
 
    public void printOptimalParens(int[][] s,int i, int j){    
        if(i == j){
            System.out.print("A"+i); 
        }
        else{
            System.out.print("(");
            printOptimalParens(s,i, s[i][j]);
            printOptimalParens(s,s[i][j] + 1, j);
            System.out.print(")");
        }
    }
}
