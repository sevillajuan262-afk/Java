class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
    String original = Input.readFile("Original.txt");
    String encoded = encode(original);
    String decoded = decode(encoded);
    print("Encoded:");
    print(encoded);
    print("Decoded:");
    print(decoded);
    print("Matches original: " + original.equals(decoded));
  }

  String encode(String text){
    String result = "";
    for (int i = 0; i < text.length(); i++) {
      result += (char)(text.charAt(i) + 3);
    }
    return result;
  }

  String decode(String text){
    String result = "";
    for (int i = 0; i < text.length(); i++) {
      result += (char)(text.charAt(i) - 3);
    }
    return result;
  }

  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}