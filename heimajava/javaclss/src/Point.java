public class Point {
        private int x;
        private int y;
        private static int PointOfInstance;
        static {
            PointOfInstance = 0;
            System.out.println("in Point static block");
        }
        public Point (int x,int y){
            this.x = x;
            this.y= y;
            System.out.println("this is in the creat a new");
        }

        public Point(){
            // this.x=0;
            // this.y = 0;
            this(0,0);
            System.out.println("this is the init");
        }

        public int getx(int x){
            return x;
        }
        public int gety(int y){
            return y;
        }

}
