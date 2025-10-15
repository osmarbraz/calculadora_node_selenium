
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Principal {

    public static void somaTest(WebDriver driver) {
        // (2) Localiza o elemento
        WebElement valorA = driver.findElement(By.name("valorA"));
        // (3-1) Digite algo para cadastrar
        valorA.sendKeys("10");
        // (2) Localiza o elemento
        WebElement valorB = driver.findElement(By.name("valorB"));
        // (3-1) Digite algo para cadastrar
        valorB.sendKeys("20");
        // (2) Localiza o elemento
        WebElement operacao = driver.findElement(By.name("operacao"));
        // (3-1) Digite algo para cadastrar
        operacao.sendKeys("adicao");
        // (2) Localiza o elemento        
        WebElement botao = driver.findElement(By.name("Calcular"));
        // (3-2) Agora envie o formulário. O WebDriver encontrará o formulário para nós a partir do elemento
        botao.submit();
        //Pausa a execução por 1 segundo para permitir que a página carregue com a resposta.
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // (3-3) Aguardar até 10 segundos por uma condição
        //WebElement corpo = driver.findElement(By.tagName("body"));
        //Wait<WebDriver> espera = new WebDriverWait(driver, Duration.ofSeconds(10));       
        // espera.until(d -> corpo.isDisplayed());
        // (4) Verifique o conteúdo da página 
        WebElement corpoElementoTexto = driver.findElement(By.tagName("body"));
        String texto = corpoElementoTexto.getText();
        //System.out.println("Texto de retorno: " + texto);        
        //Verifica se o texto da página está correto         
        if (texto.contains("10 + 20 = 30")) {
            System.out.println("PASSOU SOMA");
        } else {
            System.out.println("FALHOU SOMA");
        }
    }
    
    public static void diferencaTest(WebDriver driver) {
        // (2) Localiza o elemento
        WebElement valorA = driver.findElement(By.name("valorA"));
        // (3-1) Digite algo para cadastrar
        valorA.sendKeys("10");
        // (2) Localiza o elemento
        WebElement valorB = driver.findElement(By.name("valorB"));
        // (3-1) Digite algo para cadastrar
        valorB.sendKeys("20");
        // (2) Localiza o elemento
        WebElement operacao = driver.findElement(By.name("operacao"));
        // (3-1) Digite algo para cadastrar
        operacao.sendKeys("subtracao");
        // (2) Localiza o elemento        
        WebElement botao = driver.findElement(By.name("Calcular"));
        // (3-2) Agora envie o formulário. O WebDriver encontrará o formulário para nós a partir do elemento
        botao.submit();
        //Pausa a execução por 1 segundo para permitir que a página carregue com a resposta.
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // (3-3) Aguardar até 10 segundos por uma condição
        //WebElement corpo = driver.findElement(By.tagName("body"));
        //Wait<WebDriver> espera = new WebDriverWait(driver, Duration.ofSeconds(10));       
        // espera.until(d -> corpo.isDisplayed());
        // (4) Verifique o conteúdo da página 
        WebElement corpoElementoTexto = driver.findElement(By.tagName("body"));
        String texto = corpoElementoTexto.getText();
        //System.out.println("Texto de retorno: " + texto);        
        //Verifica se o texto da página está correto         
        if (texto.contains("10 - 20 = -10")) {
            System.out.println("PASSOU DIFERENÇA");
        } else {
            System.out.println("FALHOU DIFERENÇA");
        }
    }

    public static void produtoTest(WebDriver driver) {
        // (2) Localiza o elemento
        WebElement valorA = driver.findElement(By.name("valorA"));
        // (3-1) Digite algo para cadastrar
        valorA.sendKeys("10");
        // (2) Localiza o elemento
        WebElement valorB = driver.findElement(By.name("valorB"));
        // (3-1) Digite algo para cadastrar
        valorB.sendKeys("20");
        // (2) Localiza o elemento
        WebElement operacao = driver.findElement(By.name("operacao"));
        // (3-1) Digite algo para cadastrar
        operacao.sendKeys("multiplicacao");
        // (2) Localiza o elemento        
        WebElement botao = driver.findElement(By.name("Calcular"));
        // (3-2) Agora envie o formulário. O WebDriver encontrará o formulário para nós a partir do elemento
        botao.submit();
        //Pausa a execução por 1 segundo para permitir que a página carregue com a resposta.
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // (3-3) Aguardar até 10 segundos por uma condição
        //WebElement corpo = driver.findElement(By.tagName("body"));
        //Wait<WebDriver> espera = new WebDriverWait(driver, Duration.ofSeconds(10));       
        // espera.until(d -> corpo.isDisplayed());
        // (4) Verifique o conteúdo da página 
        WebElement corpoElementoTexto = driver.findElement(By.tagName("body"));
        String texto = corpoElementoTexto.getText();
        //System.out.println("Texto de retorno: " + texto);        
        //Verifica se o texto da página está correto         
        if (texto.contains("10 * 20 = 200")) {
            System.out.println("PASSOU PRODUTO");
        } else {
            System.out.println("FALHOU PRODUTO");
        }
    }
    
    public static void quocienteTest(WebDriver driver) {        
        // (2) Localiza o elemento
        WebElement valorA = driver.findElement(By.name("valorA"));
        // (3-1) Digite algo para cadastrar
        valorA.sendKeys("10");
        // (2) Localiza o elemento
        WebElement valorB = driver.findElement(By.name("valorB"));
        // (3-1) Digite algo para cadastrar
        valorB.sendKeys("20");
        // (2) Localiza o elemento
        WebElement operacao = driver.findElement(By.name("operacao"));
        // (3-1) Digite algo para cadastrar
        operacao.sendKeys("divisao");
        // (2) Localiza o elemento        
        WebElement botao = driver.findElement(By.name("Calcular"));
        // (3-2) Agora envie o formulário. O WebDriver encontrará o formulário para nós a partir do elemento
        botao.submit();
        //Pausa a execução por 1 segundo para permitir que a página carregue com a resposta.
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // (3-3) Aguardar até 10 segundos por uma condição
        //WebElement corpo = driver.findElement(By.tagName("body"));
        //Wait<WebDriver> espera = new WebDriverWait(driver, Duration.ofSeconds(10));       
        // espera.until(d -> corpo.isDisplayed());
        // (4) Verifique o conteúdo da página 
        WebElement corpoElementoTexto = driver.findElement(By.tagName("body"));
        String texto = corpoElementoTexto.getText();
        //System.out.println("Texto de retorno: " + texto);        
        //Verifica se o texto da página está correto         
        if (texto.contains("10 / 20 = 0.5")) {
            System.out.println("PASSOU QUOCIENTE");
        } else {
            System.out.println("FALHOU QUOCIENTE");
        }
      ;
    }
    
    public static void main(String[] args) {
        // Cria uma nova instância do driver do Chrome
        WebDriver driver = new ChromeDriver();
        // (1) Acessar uma página
        driver.get("https://calculadora-reactjs-bootstrap-vercel.vercel.app");
        
        //Testa as operações
        somaTest(driver);
        diferencaTest(driver);
        produtoTest(driver);
        quocienteTest(driver);
        
        //Fecha o navegador
        driver.quit();
    }
}
