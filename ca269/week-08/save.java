        try {
            Scanner input = new Scanner(new File("characters.csv"));
            input.useDelimiter(",");
            
            while (input.hasNext()) {
                String[] data = input.next().split(",");
                
                for (String item : data) {
                    System.out.print(item + " ");
                }
                System.out.println();
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }