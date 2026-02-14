
 public  class MyString
{
    int lengthOccupied = 0;
    char[] string;

    static char[] strii;

    MyString()
    {
        string = new char[10];
    }

    MyString(char[] chars)
    {
        lengthOccupied = chars.length;
        string = chars;
    }

    MyString(int len, char[] chars)
    {
        lengthOccupied = chars.length;
        string = new char[len];
        string = chars;
    }

    MyString(int len)
    {
        string = new char[len];
    }

    void update(int index, char updatedValue)
    {
        if (index >0 && index < string.length)  // .length is for char array, .length() is method in String class
        {  
            string[index] = updatedValue;
        }
        // else
        // {
        //     insert(index, updatedValue);
        // }
    }

    void insert(int index, char newValue)
    {
        if(index < 0)
        {
            index = negIndex(index);
        }

        if (index < string.length)
        {
            char[] stringNew = new char[string.length + 1];
            for (int i = 0; i < index; i++)
            {
                stringNew[i] = string[i];
            }
            stringNew[index] = newValue;
            for (int i = index; i < string.length; i++)
            {
                stringNew[i + 1] = string[i];
            }
            string = stringNew;
        }
        else
        {
            char[] stringNew = new char[index + 10];
            
            for (int i = 0; i < string.length; i++)
            {
                stringNew[i] = string[i];
            }
                
            stringNew[index] = newValue;
            
            string = stringNew;
            
        }
        
        lengthOccupied += 1;
        
    }
    
    
    void append(char newValue)
    {
        int ind = lengthOccupied;
        insert(ind, newValue);
    }


    void remove(int index)
    {
        if(index < 0)
        {
            index = negIndex(index);
        }

        if (index < string.length)
        {
            char[] stringNew = new char[string.length - 1];
            for (int i = 0; i < index; i++)
            {
                stringNew[i] = string[i];
            }
            for (int i = index + 1; i < string.length; i++)
            {
                stringNew[i - 1] = string[i];
            }
            string = stringNew;
        }
        
        lengthOccupied -= 1;
    }

    void delete(char c)
    {
        for (int i = 0; i < string.length; i++)
        {
            if (string[i] == c)
            {
                remove(i);
                lengthOccupied -= 1;
                i--;         //not to miss the immediate next element of deleted char
            }
        }
        
    }

    char get(int index)
    {
        if(index < 0)
        {
            index = negIndex(index);
        }

        if (index < string.length)
        {
            return string[index];
        }
        else{
            return '\0';
        }
    }

    int indexOf(char c)
    {
        for (int i = 0; i < string.length; i++)
        {
            if (string[i] == c)
            {
                return i;
            }
        }

        return -1;
    }

    int negIndex(int negIndex)
    {
        if (negIndex < 0 && negIndex >= -string.length)
        {
            return string.length + negIndex;
        }
        else
        {
            return -1;
        }
    }

    static char[] toString(int num)
    {
        MyString str = new MyString();    // object is created so that non-static method can be called inside static method
        int t;

        if (num == 0)
        {
            str.insert(0, '0');
        }
        else if(num < 0)
        {
            str.insert(0, '-');
            num = -num;
            while(num != 0)
            {
                t = num % 10;
                str.insert(1, (char)(t + '0'));
                num = num / 10;
            }

        }
        else
        {
            while(num != 0)
            {
                t = num % 10;
                str.insert(0, (char)(t + '0'));
                num = num / 10;
            }
        }
        

        strii = str.string;  // string is non - static char[] cannot be returned in static (I guess)

        return strii;
    }
    
    int length()
    {
        return lengthOccupied;
    }
    
    void concatenate(MyString s1, MyString s2)
    {
        int i;
        char[] c1 = s1.string;
        char[] c2 = s2.string;
        for (i = 0; i < s1.length(); i++)
        {
            append(c1[i]);
        }
        for (i = 0; i < s2.length(); i++)
        {
            append(c2[i]);
        }
        
    }
    
    void display()
    {
        for (int i = 0; i < lengthOccupied; i++)
        {
            System.out.print(string[i]);
        }
        System.out.println( );
    }

    boolean equals(MyString s)
    {
        if (lengthOccupied != s.length())
        {
            return false;
        }
        else
        {
            for (int i = 0; i < lengthOccupied; i++)
            {
                if (string[i] != s.string[i])
                {
                    return false;
                }
            }
            return true;
        }
    }

    int compare(MyString s)
    {
        int minLength = s.length();

        if (lengthOccupied < s.length())
        {
            minLength = lengthOccupied;
        }

        for (int i = 0; i < minLength; i++)
        {
            if (string[i] != s.string[i])
            {
                return string[i] - s.string[i];
            }
        }

        if (lengthOccupied < s.length())
        {
            return - (int) s.string[minLength];
        }
        else if (lengthOccupied > s.length())
        {
            return (int) string[minLength];
        }
        else
        {
            return 0;
        }
        
    }
}

class Program
{
    public static void main(String[] args)
    {
        int i;
        
        char[] chars = { 'H', 'e', 'l', '0', 'g' };

        MyString myString = new MyString(chars);

        System.out.println(myString.get(-2)); 
        myString.insert(2, 'l');
        myString.update(4, ' ');
        
        
        
        char[] str = MyString.toString(-23487);
        for (i = 0; i < str.length; i++)
        {
            System.out.print(str[i]);
        }
        System.out.println();
        
        
        

        MyString s12 = new MyString();
        s12.insert(0,'s');
        s12.insert(0, 'o');
        s12.insert(0, 'h');
        s12.append('t');
        System.out.print(s12.get(0));
        System.out.println(s12.string[1]);
        System.out.println(s12.string.length);
        System.out.println(s12.length());
        
        s12.display();
        
        
        MyString concatenatedStrings = new MyString();
        concatenatedStrings.concatenate(myString,s12);
        
        for(i = 0; i < concatenatedStrings.length(); i++)
        {
            System.out.print(concatenatedStrings.string[i]);
        }
        System.out.println();
        
        
        
        MyString s1 = new MyString();
        s1.append('S');
        s1.append('u');
        s1.append('n');
        
        MyString s2 = new MyString();
        s2.append('S');
        s2.append('u');
        s2.append('n');
        s2.append('d');
        s2.append('a');
        s2.append('y');
        
        s1.display();
        s2.display();
        
        int y = s1.compare(s2);
        System.out.println(y);
        
    }
}
