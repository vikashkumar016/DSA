class ParkingSystem {
       
        int[] avail=new int[3];
    public ParkingSystem(int big, int medium, int small) {
       avail[0]=big;
       avail[1]=medium;
       avail[2]=small;
    }
    
    public boolean addCar(int carType) {
       int idx=carType-1;
       if(avail[idx]>0){
        avail[idx]--;
        return true;
       }
       return false;
    }
}

/**
 * Your ParkingSystem object will be instantiated and called as such:
 * ParkingSystem obj = new ParkingSystem(big, medium, small);
 * boolean param_1 = obj.addCar(carType);
 */