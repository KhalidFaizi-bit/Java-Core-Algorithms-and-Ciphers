public class DNA {
    public static String generateComplement(String dna) {
        StringBuilder complement = new StringBuilder();
        
        for (char base : dna.toCharArray()) {
            switch (base) {
                case 'A' -> complement.append('T');
                case 'T' -> complement.append('A');
                case 'C' -> complement.append('G');
                case 'G' -> complement.append('C');
                default  -> complement.append(base); // Keep unknown chars as is
            }
        }
        return complement.toString();
    }

    public static void main(String[] args) {
        String input = "ATGCCGTA"; // Sample Input
        System.out.println("Input: " + input);
        System.out.println("Complement: " + generateComplement(input));
    }
}
