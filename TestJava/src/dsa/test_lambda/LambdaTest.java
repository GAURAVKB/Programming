package dsa.test_lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LambdaTest {
    public static void main(String args[]){
        ObjCategoryDto objCategoryDto = new
                ObjCategoryDto();
        objCategoryDto.setCategoryId(1001L);
        objCategoryDto.setCategoryName("cat_1");

        ObjCategoryDto objCategoryDto2 = new ObjCategoryDto();
        objCategoryDto2.setCategoryId(1002L);
        objCategoryDto2.setCategoryName("cat_2");

        ObjectiveSettingDetailDto objectiveSettingDetailDto = new ObjectiveSettingDetailDto();
        objectiveSettingDetailDto.setCategoryId(objCategoryDto);
        objectiveSettingDetailDto.setObjSettingId(1);
        objectiveSettingDetailDto.setObjId(11);

        ObjectiveSettingDetailDto objectiveSettingDetailDto2 = new ObjectiveSettingDetailDto();
        objectiveSettingDetailDto2.setCategoryId(objCategoryDto2);
        objectiveSettingDetailDto2.setObjSettingId(2);
        objectiveSettingDetailDto2.setObjId(112);

        ObjectiveSettingDetailDto objectiveSettingDetailDto3 = new ObjectiveSettingDetailDto();
        objectiveSettingDetailDto3.setCategoryId(objCategoryDto2);
        objectiveSettingDetailDto3.setObjSettingId(1);
        objectiveSettingDetailDto3.setObjId(11);

        List<ObjectiveSettingDetailDto> objectiveSettingDetailDtos = new ArrayList<>();
        objectiveSettingDetailDtos.add(objectiveSettingDetailDto);
        objectiveSettingDetailDtos.add(objectiveSettingDetailDto2);
        objectiveSettingDetailDtos.add(objectiveSettingDetailDto3);

        Map<String, List<ObjectiveSettingDetailDto>> map = objectiveSettingDetailDtos.stream().collect(Collectors.groupingBy(
                x->x.getCategoryId().getCategoryName()
        ));

//        Map<Long, List<Long>> map = objectiveSettingDetailDtos.stream().collect(Collectors.groupingBy(
//                x->x.getCategoryId().getCategoryId(),ObjectiveSettingDetailDto::getObjSettingId
//        ));
        map.forEach((x,y)->System.out.println(x+"   "+y));


    }
}
