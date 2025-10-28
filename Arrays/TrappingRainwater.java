package Arrays;

public class TrappingRainwater {

    //Function to create a water Trapping
    public static void Trap(int arr[], int len){

        //For Finding the leftMax value 
        int LeftMax [] = new int[len];
        LeftMax[0] = arr[0];
        for(int i = 1; i<len; i++){
            LeftMax[i] = Math.max(arr[i],LeftMax[i-1]);
        }

        //for finding the RightMax Value
        int RightMax[] = new int[len];
        RightMax[len-1] = arr[len-1];
        for(int i=len-2; i>=0; i--){
            RightMax[i] = Math.max(arr[i], RightMax[i+1]);
        }

        int Trappingwater = 0;
        for(int i = 0; i<len; i++){
            int WaterLevel = Math.min(LeftMax[i], RightMax[i]);
            Trappingwater = Trappingwater + (WaterLevel - arr[i]);
        }

        System.out.print(Trappingwater);
        System.out.println();
    }


    public static void main(String[] args){
        int arr[] = {4,2,0,6,3,2,5};
        int len = arr.length;

        System.out.print("The units of water will store in b/w bulidings is : ");
        Trap(arr, len);



    }
}
