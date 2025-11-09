import metier.IMetier;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import presentation.Presentation2;

import static org.junit.Assert.assertEquals;

public class OcpSelectionTest {

    private AnnotationConfigApplicationContext ctx;

    @Before
    public void setUp() {
        ctx = new AnnotationConfigApplicationContext();
    }

    @After
    public void tearDown() {
        if (ctx != null) {
            ctx.close();
        }
        System.clearProperty("dao.target");
    }

    @Test
    public void devProfileChoisitDao2_300() {
        ctx.getEnvironment().setActiveProfiles("dev");
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        assertEquals(300.0, metier.calcul(), 1e-6);
    }

    @Test
    public void prodProfileChoisitDao_200() {
        ctx.getEnvironment().setActiveProfiles("prod");
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        assertEquals(200.0, metier.calcul(), 1e-6);
    }

    @Test
    public void fileProfileChoisitDaoFile_360() {
        ctx.getEnvironment().setActiveProfiles("file");
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        assertEquals(360.0, metier.calcul(), 1e-6);
    }

    @Test
    public void apiProfileChoisitDaoApi_440() {
        ctx.getEnvironment().setActiveProfiles("api");
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        assertEquals(440.0, metier.calcul(), 1e-6);
    }

    @Test
    public void aliasProfileChoisitDaoApi_440() {
        ctx.getEnvironment().setActiveProfiles("alias");
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        assertEquals(440.0, metier.calcul(), 1e-6);
    }

    @Test
    public void propertySelectionChoisitDaoTarget_360() {
        System.setProperty("dao.target", "daoFile");
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        assertEquals(360.0, metier.calcul(), 1e-6);
    }
}
