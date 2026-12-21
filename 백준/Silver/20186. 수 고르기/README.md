# [Silver IV] 수 고르기 - 20186 

[문제 링크](https://acmicpc.net/problem/20186) 

### 성능 요약

메모리: 15824 KB, 시간: 123 ms, 언어: Java 11, 점수: 100점

### 분류

그리디, 수학, 정렬

### 제출 일자

2026년 12월 21일 13:37:01

### 문제 설명

<p>N개의 자연수가 좌우로 배열되어 있다. 여러분은 이 중 K개를 골라야 한다. 고를 때는 K개 모두를 한번에 골라야 한다.</p>

<p>여러분이 고른 수 각각에 대해서 그 수의 점수를 계산할 것이다. 점수는 자신의 수에서 자신의 왼쪽에 있는 수 중 선택된 수의 개수를 뺀 값이다. 이렇게 고른 수 각각에 그 점수를 계산한 후 전체점수는 계산된 점수들의 합이다. 여러분은 전체점수가 최대가 되도록 K개의 수를 골라야 한다.</p>

<p>예를 들어서, N = 5개의 자연수가 순서대로 2 3 1 2 1 로 주어지고, K = 3이라고 하자. 만약 첫 번째 2와 두 개의 1을 골랐다면, 각 수의 점수를 계산해서 나열하면 2 0 −1과 같다. 따라서 전체 점수는 1이다. 만약 첫 번째 2와 3, 그리고 두 번째 2를 고르고, 각 수의 점수를 계산해서 나열하면, 2 2 0과 같다. 따라서 전체점수는 4이다. 이 예에서 전체점수의 최댓값은 4이다.</p>

<p>N개의 자연수 배열과 양의 정수 K가 주어질 때, 전체점수의 최댓값을 출력하는 프로그램을 작성하시오.</p>

### 입력 

 <p>첫 번째 줄에 N과 K가 공백 하나를 사이로 두고 주어진다. 두 번째 줄에 N개의 자연수가 공백 하나를 사이에 두고 주어진다.</p>

### 출력 

 <p>첫 번째 줄에 주어진 N개의 수 중 K개의 수를 고를 때, 전체점수의 최댓값을 출력한다.</p>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>4</td><td class="subtask-body"><p>N ≤ 3</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>25</td><td class="subtask-body"><p>N ≤ 20</p>
</td></tr><tr data-subtask-id="3"><td>3</td><td>7</td><td class="subtask-body"><p>K = 1</p>
</td></tr><tr data-subtask-id="4"><td>4</td><td>9</td><td class="subtask-body"><p>K = 2</p>
</td></tr><tr data-subtask-id="5"><td>5</td><td>15</td><td class="subtask-body"><p>주어지는 N개의 수가 단조증가(감소하지 않는 순서)로 정렬되어 있다. 이는 즉, N개의 수 각각에 대해 그 수의 왼쪽에는 해당 수 이하의 값들만 있고, 오른쪽에는 해당 수 이상의 값들만 있다는 뜻이다.</p>
</td></tr><tr data-subtask-id="6"><td>6</td><td>40</td><td class="subtask-body"><p>추가 제약 조건 없음</p>
</td></tr></tbody></table></div>

