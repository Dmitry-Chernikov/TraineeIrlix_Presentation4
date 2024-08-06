package com.irlix.presentation4.PayClient.services;

/**
 * Create by dmitry on 03.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 03.08.2024
 * @project : PayClient
 * Класс PayServiceTest
 */

import com.irlix.presentation4.PayClient.dto.PayDto;
import com.irlix.presentation4.PayClient.mappers.PayMapper;
import com.irlix.presentation4.PayClient.repositories.PayRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.ArgumentMatchers.isNull;

//@SpringBootTest
class PayServiceTest {

    @Mock
    //@MockBean //создаёт фиктивную реализацию
    //@Autowired
    private PayMapper payMapper; //= Mockito.mock(UnitsMapper.class);

    @Mock
    //@MockBean
    //@Autowired
    private PayRepository payRepository; // = Mockito.mock(UnitsRepository.class);

    @Mock
    private ClientService clientService;

    //@InjectMocks //создаёт макет реализации, дополнительно вводит в него фиктивные реализации
    private final PayService payService = new PayService(clientService, payRepository, payMapper);
    private UUID id = new UUID(0,0);


    @BeforeEach // Выполнять пред каждым
    public void init() {
    }

    @AfterEach
    public void tearDown() {
    }

    @DisplayName("Тест saveTest")
    @Test
    void saveTest() {
        PayDto payDto = new PayDto();
        payDto.setDate(LocalDate.now());
        payDto.setSum(BigDecimal.valueOf(450.10));
        payDto.getRecipientDto().setName("Bairn");
        payDto.setDescription("Payment for a burger");
        payDto.getClientDto().setName("Dmitry");
        payService.save(payDto);
        id = payDto.getId();

        assertEquals(payService.getById(id).getClientDto().getName(), Objects.requireNonNull(payRepository.findById(id).orElse(null)).getClient().getName());
    }

    @DisplayName("Тест findAllTest")
    @Test
    void findAllTest() {
        assertEquals(payRepository.findAll(), payService.getAll().stream().map(payMapper::toEntity).toList());
    }

    @DisplayName("Тест updateTest")
    @Test
    void updateTest() {
        PayDto payDto = payService.getById(id);
        payDto.getClientDto().setName("Vova");
        payService.save(payDto);
        assertEquals(payService.getById(id).getClientDto().getName(), Objects.requireNonNull(payRepository.findById(id).orElse(null)).getClient().getName());
    }


    @DisplayName("Тест getByIdTest")
    @Test
    void getByIdTest() {
        assertEquals(payService.getById(id).getId(), Objects.requireNonNull(payRepository.findById(id).orElse(null)).getId());
    }


    @DisplayName("Тест deleteByIdTest")
    @Test
    void deleteByIdTest() {
        if (isNull() != payService.getById(id)) {
            payService.delete(id);
            assertEquals(payRepository.findById(id), Optional.empty(), "Строка " + id + " удалена");
            return;
        }
        assertNotEquals(payRepository.findById(id), Optional.empty(), "Строка не найдена");
    }
}
