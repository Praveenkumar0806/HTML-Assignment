class CustomSortString{
    public String customSortString(String s1, String s2) {

          char[] ch = s2.toCharArray();

        StringBuilder tmp = new StringBuilder();

        for (int i = 0; i < s1.length(); i++) {

            char ch1 = s1.charAt(i);

            for (int j = 0; j < ch.length; j++) {

                if (ch1 == ch[j] && ch[j] != ' ') {
                    tmp.append(ch[j]);
                    ch[j] = ' ';
                }
            }
        }

        for (int i = 0; i < ch.length; i++) {

            if (ch[i] != ' ') {
                tmp.append(ch[i]);
            }
        }

        return tmp.toString();
    }
}