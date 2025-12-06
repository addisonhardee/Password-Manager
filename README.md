# Addison-Hardee-Honors-Project-CS180
Summary: The goal of this project was to create a password management system that allows users to login, create an account, access their saved passwords, add new passwords, remove passwords, generate new passwords, and check password strength. 

Compile and Run: To compile the code in terminal open the path to the file through cd path and then run javac *.java. Then to run the code use java Main to run the main method once it is completed

Classes and Descriptions:

Encryption and Interface:
Uses XOR encryption to hide the users passwords for the manager. Also dencrypts users passwords for login purposes.

LoginGUI;
This is the GUI for the first page of the manager. Here users either login with existing credentials or enter new account information and create an account.

Login Manager and Interface:
The login manager holds the code implemented to allow users access upon login.

MainGUI;
The MainGUI is the GUI that holds the dashboard for users upon logging in. Users have the option to find their logged passwords and information from a website, enter new account information for the password, remove accound information, genrate new passwords for different websites or until satisfied with the password, and finally check the strength of a password with the password strength check that is a percent of security from 0 to 100.

PasswordEntry and Interface:
PasswordEntry holds the methods used to input new information for a password including the website it is used for, the username of the website, the email address of the website, and of course the password.

PasswordGenerator and Interface:
PasswordGenerator holds the code used to create a password based on user input. Users can request the length of the password, upper case letters (which upon request will alternate with a lower case letter 50% of the time to make the password more secure), numbers, and a list of special characters. 

PasswordManager and Interface:
PasswordManager holds the methods to add and remove passwords from the file.

PasswordStorage and Interface:
PasswordStorage holds the methods for accessing information regarding the password for a website and is used to either store new entries or remove old ones upon request.

PasswordStrength and Interface:
Finally, PasswordStrength holds the code for checking security of an input passsword based on variety of characters and overall length.


