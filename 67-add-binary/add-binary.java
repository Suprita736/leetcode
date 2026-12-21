class Solution {
    public String addBinary(String a, String b) {
        String s = "";
        int anum = 0,bnum = 0,i = a.length()-1,j = b.length()-1,c = 0;
        while(i >= 0 && j >= 0){
            anum = Character.getNumericValue(a.charAt(i));
            bnum = Character.getNumericValue(b.charAt(j));
            if((c == 0 && anum == 1 && bnum == 1) || (c == 1 && anum == 0 && bnum == 1) || (c == 1 && anum == 1 && bnum == 0)){
                s = "0" + s;
                c = 1;
            }
            else if(c == 1 && anum == 1 && bnum == 1)
                s = "1" + s;
            else if ((c == 0 && anum == 1 && bnum == 0) || (c == 1 && anum == 0 && bnum == 0) || (c == 0 && anum == 0 && bnum == 1)){
                s = "1" + s;
                c = 0;
            }
            else
                s = "0" + s;
            i--;
            j--;
        }
        if(i >= 0){
            while(i >= 0){
                anum = Character.getNumericValue(a.charAt(i));
                if((c == 1 && anum == 1) || (c == 0 && anum == 0)){
                    s = "0" + s;
                }
                else if((c == 0 && anum == 1) || (c == 1 && anum == 0)){
                    s = "1" + s;
                    c = 0;
                }
                i--;
            }
        }
        else if(j >= 0){
            while(j >= 0){
                bnum = Character.getNumericValue(b.charAt(j));
                if((c == 1 && bnum == 1) || (c == 0 && bnum == 0)){
                    s = "0" + s;
                }
                else if((c == 0 && bnum == 1) || (c == 1 && bnum == 0)){
                    s = "1" + s;
                    c = 0;
                }
                j--;
            }
        }
        if(c == 1)
            s = "1" + s;
        return s;
    }
}