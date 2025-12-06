void main(){
    Random rand = new Random();
    int[] array = new int[50];
    for (int i = 0; i < array.length; i++){
        array[i] = rand.nextInt(100);
        for (int ii = 0; ii < i; ii++){
            while (array[ii] == array[i]){
                array[i] = rand.nextInt(100);
            }
        }
    }
    Arrays.sort(array);
    for (int num : array) {
        System.out.print(num + " ");
}
}