package com.example.learning.service;
import com.example.learning.dto.GroupDto;
import com.example.learning.entity.Group;
import com.example.learning.exception.NotFoundException;
import com.example.learning.mappers.GroupMapper;
import com.example.learning.repository.GroupRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GroupService {
    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    public GroupDto findById(Long id) {
        return groupMapper.toDto(groupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Group not found")));
    }

    public Page<GroupDto> findAll(Pageable pageable) {
        return groupRepository.findAll(pageable).map(groupMapper::toDto);
    }

    @Transactional
    public GroupDto create(GroupDto groupDto) {
        Group group = new Group();
        group.setGroupName(groupDto.groupName());
        Group newGroup = groupRepository.save(group);
        return groupMapper.toDto(newGroup);
    }

    @Transactional
    public void delete(Long id) {
        if (groupRepository.existsById(id)) {
            groupRepository.deleteById(id);
        } else {
            throw new NotFoundException("Group not found");
        }
    }

    @Transactional
    public GroupDto update(Long id, GroupDto groupDto) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Group not found"));
        group.setGroupName(groupDto.groupName());
        return groupMapper.toDto(groupRepository.save(group));
    }
}