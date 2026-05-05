import dao.*;
import domain.Acessorio;
import domain.Carro;
import domain.Marca;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class CarroTest {

    private ICarroDao carroDao;
    private IMarcaDao marcaDao;
    private IAcessorioDao acessorioDao;

    public CarroTest() {
        carroDao = new CarroDao();
        marcaDao = new MarcaDao();
        acessorioDao = new AcessorioDao();
    }

    @Test
    public void cadastrar() {

        Marca marca = criarMarca("Toyota");

        Acessorio a1 = criarAcessorio("Ar-condicionado");
        Acessorio a2 = criarAcessorio("Direção elétrica");

        Carro carro = new Carro();
        carro.setModelo("Corolla");
        carro.setMarca(marca);
        carro.add(a1);
        carro.add(a2);

        carro = carroDao.cadastrar(carro);

        assertNotNull(carro);
        assertNotNull(carro.getId());

        Carro carroBD = carroDao.buscarPorId(carro.getId());
        assertNotNull(carroBD);
        assertEquals(carro.getId(), carroBD.getId());
        assertEquals("Corolla", carroBD.getModelo());
    }

    private Marca criarMarca(String nome) {
        Marca marca = new Marca();
        marca.setNome(nome);
        return marcaDao.cadastrar(marca);
    }

    private Acessorio criarAcessorio(String nome) {
        Acessorio acessorio = new Acessorio();
        acessorio.setNome(nome);
        return acessorioDao.cadastrar(acessorio);
    }
}