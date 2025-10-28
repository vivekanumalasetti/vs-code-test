package Strings;

public class Directions {

    //Method to find the direction and distance b/w them
    public static float dir(String path){
        int x = 0;
        int y = 0;

        for(int i=0; i<path.length(); i++){
            int dir = path.charAt(i);

            if (dir == 'N') {
                y++;
            } else if(dir == 'S'){
                y--;
            } else if(dir == 'W'){
                x--;
            } else if(dir == 'E'){
                x++;
            }
        }

        int x2 = x*x;
        int y2 = y*y;

        float value = (float) Math.sqrt(x2 + y2);

        return value;
    }
    
    public static void main(String[] args){
        String path = "WNEENESENNN";

        System.out.println(dir(path));
    }
}
