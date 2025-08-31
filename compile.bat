javac -d bin\production\J4COLORTHEOREM src\controller\*.java src\model\*.java src\view\*.java src\conf\*.java
copy src\config.txt bin\production\J4COLORTHEOREM
mkdir bin\production\J4COLORTHEOREM\utils
copy src\utils\* bin\production\J4COLORTHEOREM\utils


PAUSE
