package store.controller;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import store.service.StoreService;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class StoreControllerTest  extends NsTest {

    @Test
    void 파일에_있는_상품_목록_출력() {
        assertSimpleTest(() -> {
            run("[물-1]","N");
            assertThat(output()).contains(
                    "- 콜라 1,000원 10개 탄산2+1",
                    "- 콜라 1,000원 10개",
                    "- 사이다 1,000원 8개 탄산2+1",
                    "- 사이다 1,000원 7개",
                    "- 오렌지주스 1,800원 9개 MD추천상품",
                    "- 오렌지주스 1,800원 재고 없음",
                    "- 탄산수 1,200원 5개 탄산2+1",
                    "- 탄산수 1,200원 재고 없음",
                    "- 물 500원 10개",
                    "- 비타민워터 1,500원 6개",
                    "- 감자칩 1,500원 5개 반짝할인",
                    "- 감자칩 1,500원 5개",
                    "- 초코바 1,200원 5개 MD추천상품",
                    "- 초코바 1,200원 5개",
                    "- 에너지바 2,000원 5개",
                    "- 정식도시락 6,400원 8개",
                    "- 컵라면 1,700원 1개 MD추천상품",
                    "- 컵라면 1,700원 10개"
            );
        });
    }


    @ParameterizedTest
    @ValueSource(strings={"[컵라면12]","[컵라면-d]","[12-12]"})
    void 상품과수량_예외_테스트(String text) {
        assertSimpleTest(() -> {
            runException(text, "N", "N");
            assertThat(output()).contains("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
        });
    }

    @ParameterizedTest
    @ValueSource(strings={"k","2"})
    void 맴버십할인_예외_테스트(String text) {
        assertSimpleTest(() -> {
            runException("[컵라면-12]", text, "N");
            assertThat(output()).contains("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
        });
    }

    @ParameterizedTest
    @ValueSource(strings={"k","2"})
    void 추가구매_예외_테스트(String text) {
        assertSimpleTest(() -> {
            runException("[컵라면-12]", "N", text);
            assertThat(output()).contains("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
        });
    }

    @Override
    protected void runMain() {
        StoreService service = new StoreService();
        StoreController controller = new StoreController(service);
        controller.startStore();
    }

}